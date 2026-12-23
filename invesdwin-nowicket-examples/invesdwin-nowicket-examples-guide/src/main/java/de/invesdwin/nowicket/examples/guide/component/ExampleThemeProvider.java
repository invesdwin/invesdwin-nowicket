package de.invesdwin.nowicket.examples.guide.component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.concurrent.NotThreadSafe;

import de.agilecoders.wicket.core.markup.html.themes.bootstrap.BootstrapTheme;
import de.agilecoders.wicket.core.settings.DefaultThemeProvider;
import de.agilecoders.wicket.core.settings.ITheme;
import de.agilecoders.wicket.core.settings.ThemeProvider;
import de.agilecoders.wicket.themes.markup.html.bootstrap.BootstrapThemeTheme;
import de.agilecoders.wicket.themes.markup.html.bootswatch.BootswatchTheme;
import de.agilecoders.wicket.themes.markup.html.bootswatch.BootswatchThemeProvider;
import de.agilecoders.wicket.themes.markup.html.material_design.MaterialDesignTheme;
import de.invesdwin.util.collections.Collections;
import de.invesdwin.util.collections.factory.ILockCollectionFactory;

@NotThreadSafe
public class ExampleThemeProvider extends DefaultThemeProvider {

    private static final Set<ITheme> THEMES = ILockCollectionFactory.getInstance(false).newSet();
    private static final Set<ThemeProvider> THEME_PROVIDERS = ILockCollectionFactory.getInstance(false).newSet();
    static {
        THEMES.add(new BootstrapTheme());
        THEMES.add(new BootstrapThemeTheme());
        THEMES.add(new MaterialDesignTheme());
        THEME_PROVIDERS.add(new BootswatchThemeProvider(BootswatchTheme.Cerulean));
    }

    public ExampleThemeProvider() {
        defaultTheme(new DefaultThemeProvider().defaultTheme());
        final Map<String, ITheme> themes = ILockCollectionFactory.getInstance(false).newMap();
        themes.put(defaultTheme().name(), defaultTheme());
        addThemes(themes);
        addThemeProviders(themes);
        final Comparator<ITheme> comparator = new Comparator<ITheme>() {
            @Override
            public int compare(final ITheme o1, final ITheme o2) {
                return o1.name().compareToIgnoreCase(o2.name());
            }
        };
        final List<ITheme> sortedThemes = new ArrayList<ITheme>(themes.values());
        Collections.sort(sortedThemes, comparator);
        for (int elementIndex = 0; elementIndex < sortedThemes.size(); elementIndex++) {
            final ITheme theme = sortedThemes.get(elementIndex);
            add(theme);
        }
    }

    @Override
    public DefaultThemeProvider addDefaultTheme(final ITheme theme) {
        //ignore this call in super constructor to have a proper alphabetical ordering of themes
        return this;
    }

    private void addThemeProviders(final Map<String, ITheme> themes) {
        for (final ThemeProvider provider : THEME_PROVIDERS) {
            for (final ITheme theme : provider.available()) {
                themes.put(theme.name(), theme);
            }
        }
    }

    private void addThemes(final Map<String, ITheme> themes) {
        for (final ITheme theme : THEMES) {
            themes.put(theme.name(), theme);
        }
    }

}

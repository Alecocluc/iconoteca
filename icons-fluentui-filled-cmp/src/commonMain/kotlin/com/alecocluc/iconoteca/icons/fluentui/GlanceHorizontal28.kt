package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlanceHorizontal28: ImageVector
    get() {
        if (_GlanceHorizontal28 != null) {
            return _GlanceHorizontal28!!
        }
        _GlanceHorizontal28 = ImageVector.Builder(
            name = "GlanceHorizontal28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15f, 5.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12.25f, 13f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 10.25f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(20.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 5.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20.75f, 13f)
                horizontalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 10.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-15f, 12f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 17.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 25f)
                horizontalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 10f, 22.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7.25f, 15f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(10f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13f, 17.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.75f, 25f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 22.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 15f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal28!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal28: ImageVector? = null

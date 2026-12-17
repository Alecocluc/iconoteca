package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rss24: ImageVector
    get() {
        if (_Rss24 != null) {
            return _Rss24!!
        }
        _Rss24 = ImageVector.Builder(
            name = "Rss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(0.5f, 4.5f)
                arcTo(0.74f, 0.74f, 0f, false, true, 6f, 6.78f)
                verticalLineToRelative(-0.06f)
                curveToRelative(0f, -0.39f, 0.3f, -0.72f, 0.7f, -0.72f)
                horizontalLineToRelative(0.05f)
                curveTo(12.96f, 6f, 18f, 11.04f, 18f, 17.25f)
                verticalLineToRelative(0.05f)
                curveToRelative(0f, 0.4f, -0.33f, 0.7f, -0.72f, 0.7f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.72f, -0.75f)
                arcTo(9.75f, 9.75f, 0f, false, false, 6.75f, 7.5f)
                close()
                moveTo(13.29f, 18f)
                horizontalLineToRelative(-0.09f)
                curveToRelative(-0.4f, 0f, -0.7f, -0.35f, -0.7f, -0.75f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.75f)
                curveToRelative(-0.4f, 0f, -0.75f, -0.3f, -0.75f, -0.7f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.69f, 0.69f, 0f, false, true, 0.75f, -0.7f)
                arcTo(7.25f, 7.25f, 0f, false, true, 14f, 17.33f)
                curveToRelative(0f, 0.38f, -0.33f, 0.67f, -0.7f, 0.67f)
                close()
                moveTo(7.5f, 18f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Rss24!!
    }

@Suppress("ObjectPropertyName")
private var _Rss24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentWord48: ImageVector
    get() {
        if (_DocumentWord48 != null) {
            return _DocumentWord48!!
        }
        _DocumentWord48 = ImageVector.Builder(
            name = "DocumentWord48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.75f, 22f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 40.75f)
                verticalLineToRelative(-15.5f)
                curveTo(2f, 23.45f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(24f, 15.75f)
                curveTo(24f, 18.1f, 25.9f, 20f, 28.25f, 20f)
                horizontalLineTo(40f)
                verticalLineToRelative(19.75f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineTo(24.87f)
                curveToRelative(0.7f, -0.9f, 1.13f, -2.02f, 1.13f, -3.25f)
                verticalLineToRelative(-15.5f)
                curveToRelative(0f, -2.9f, -2.35f, -5.25f, -5.25f, -5.25f)
                horizontalLineTo(8f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineTo(24f)
                verticalLineToRelative(11.75f)
                close()
                moveTo(18.39f, 26f)
                lineToRelative(-1.75f, 9.24f)
                lineTo(14.78f, 26f)
                horizontalLineToRelative(-3.64f)
                lineToRelative(-1.78f, 9.24f)
                lineTo(7.57f, 26f)
                horizontalLineTo(4.6f)
                lineToRelative(2.9f, 14f)
                horizontalLineToRelative(3.64f)
                lineTo(13f, 31.6f)
                lineToRelative(1.78f, 8.4f)
                horizontalLineToRelative(3.6f)
                lineToRelative(3.02f, -14f)
                horizontalLineTo(18.4f)
                close()
                moveTo(26.5f, 4.37f)
                curveToRelative(0.47f, 0.21f, 0.9f, 0.5f, 1.26f, 0.88f)
                lineToRelative(11f, 10.99f)
                curveToRelative(0.36f, 0.37f, 0.66f, 0.8f, 0.87f, 1.26f)
                horizontalLineTo(28.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(4.37f)
                close()
            }
        }.build()
        return _DocumentWord48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord48: ImageVector? = null

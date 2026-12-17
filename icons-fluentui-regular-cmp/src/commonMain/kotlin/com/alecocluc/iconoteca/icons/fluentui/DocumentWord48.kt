package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWord48: ImageVector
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
                moveToRelative(4f, -18f)
                curveToRelative(1.13f, 0f, 2.22f, 0.45f, 3.01f, 1.25f)
                lineToRelative(11f, 10.99f)
                curveToRelative(0.8f, 0.8f, 1.24f, 1.88f, 1.24f, 3f)
                verticalLineToRelative(20.51f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineTo(24.87f)
                curveToRelative(0.56f, -0.7f, 0.94f, -1.56f, 1.08f, -2.5f)
                horizontalLineToRelative(9.8f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(20f)
                horizontalLineToRelative(-9.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 24f, 15.75f)
                verticalLineTo(6.5f)
                horizontalLineTo(12.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(20f)
                horizontalLineTo(8f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(18.4f, 26f)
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
                moveToRelative(8.11f, -10.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.23f)
                lineTo(26.5f, 7.52f)
                verticalLineToRelative(8.23f)
                close()
            }
        }.build()
        return _DocumentWord48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord48: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Hamburger: ImageVector
    get() {
        if (_Hamburger != null) {
            return _Hamburger!!
        }
        _Hamburger = ImageVector.Builder(
            name = "Hamburger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48.07f, 102f)
                horizontalLineTo(207.93f)
                arcToRelative(14f, 14f, 0f, false, false, 13.76f, -17f)
                curveTo(214.45f, 50.83f, 175.05f, 26f, 128f, 26f)
                reflectiveCurveTo(41.55f, 50.83f, 34.31f, 85f)
                arcToRelative(14f, 14f, 0f, false, false, 13.76f, 17f)
                close()
                moveToRelative(-2f, -14.48f)
                curveTo(52f, 59.29f, 87.25f, 38f, 128f, 38f)
                reflectiveCurveTo(204f, 59.29f, 210f, 87.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2.48f)
                horizontalLineTo(48.07f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2.48f)
                close()
                moveTo(230f, 154.36f)
                lineTo(188.1f, 169.58f)
                lineToRelative(-37.87f, -15.15f)
                arcToRelative(6f, 6f, 0f, false, false, -4.46f, 0f)
                lineTo(108f, 169.54f)
                lineTo(70.23f, 154.43f)
                arcToRelative(6f, 6f, 0f, false, false, -4.28f, -0.07f)
                lineToRelative(-44f, 16f)
                arcTo(6f, 6f, 0f, false, false, 24f, 182f)
                arcToRelative(6.11f, 6.11f, 0f, false, false, 2.05f, -0.36f)
                lineToRelative(16f, -5.8f)
                verticalLineTo(184f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                horizontalLineToRelative(96f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineTo(172.93f)
                lineToRelative(20.05f, -7.29f)
                arcToRelative(6f, 6f, 0f, false, false, -4.1f, -11.28f)
                close()
                moveTo(202f, 184f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(80f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, -26f)
                verticalLineTo(171.48f)
                lineToRelative(13.9f, -5.06f)
                lineToRelative(37.87f, 15.15f)
                arcToRelative(6f, 6f, 0f, false, false, 4.46f, 0f)
                lineTo(148f, 166.46f)
                lineToRelative(37.77f, 15.11f)
                arcToRelative(6f, 6f, 0f, false, false, 4.28f, 0.07f)
                lineTo(202f, 177.29f)
                close()
                moveTo(18f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(24f)
                arcTo(6f, 6f, 0f, false, true, 18f, 128f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null

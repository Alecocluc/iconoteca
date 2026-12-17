package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Hamburger: ImageVector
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
                moveTo(35.58f, 98.06f)
                arcToRelative(16f, 16f, 0f, false, true, -3.23f, -13.44f)
                curveTo(39.78f, 49.5f, 80f, 24f, 128f, 24f)
                reflectiveCurveToRelative(88.22f, 25.5f, 95.65f, 60.62f)
                arcTo(16f, 16f, 0f, false, true, 207.93f, 104f)
                horizontalLineTo(48.07f)
                arcTo(16f, 16f, 0f, false, true, 35.58f, 98.06f)
                close()
                moveToRelative(193.68f, 54.42f)
                lineToRelative(-41.13f, 15f)
                lineTo(151f, 152.57f)
                arcToRelative(8f, 8f, 0f, false, false, -5.94f, 0f)
                lineToRelative(-37f, 14.81f)
                lineTo(71f, 152.57f)
                arcToRelative(8f, 8f, 0f, false, false, -5.7f, -0.09f)
                lineToRelative(-44f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 5.47f, 15f)
                lineTo(40f, 178.69f)
                verticalLineTo(184f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineToRelative(-9.67f)
                lineToRelative(18.73f, -6.81f)
                arcToRelative(8f, 8f, 0f, true, false, -5.47f, -15f)
                close()
                moveTo(24f, 136f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null

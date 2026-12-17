package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HouseSimple: ImageVector
    get() {
        if (_HouseSimple != null) {
            return _HouseSimple!!
        }
        _HouseSimple = ImageVector.Builder(
            name = "HouseSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.13f, 106.72f)
                lineToRelative(-80f, -75.54f)
                lineToRelative(-0.05f, -0.05f)
                arcToRelative(12f, 12f, 0f, false, false, -16.2f, 0.05f)
                lineTo(39.93f, 106.67f)
                arcTo(12f, 12f, 0f, false, false, 36f, 115.54f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(115.54f)
                arcTo(12f, 12f, 0f, false, false, 216.13f, 106.72f)
                close()
                moveTo(212f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(115.54f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, 1.36f, -3f)
                lineTo(125.3f, 37.05f)
                arcToRelative(4f, 4f, 0f, false, true, 5.36f, 0f)
                lineToRelative(80f, 75.55f)
                arcToRelative(4f, 4f, 0f, false, true, 1.31f, 3f)
                close()
            }
        }.build()
        return _HouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSimple: ImageVector? = null

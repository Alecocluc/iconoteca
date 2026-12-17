package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HouseLine: ImageVector
    get() {
        if (_HouseLine != null) {
            return _HouseLine!!
        }
        _HouseLine = ImageVector.Builder(
            name = "HouseLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 208f)
                horizontalLineTo(224f)
                verticalLineTo(115.55f)
                arcToRelative(16f, 16f, 0f, false, false, -5.17f, -11.78f)
                lineToRelative(-80f, -75.48f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, -0.11f, -0.11f)
                arcToRelative(16f, 16f, 0f, false, false, -21.53f, 0f)
                lineToRelative(-0.11f, 0.11f)
                lineTo(37.17f, 103.77f)
                arcTo(16f, 16f, 0f, false, false, 32f, 115.55f)
                verticalLineTo(208f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-88f, 0f)
                horizontalLineTo(104f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
            }
        }.build()
        return _HouseLine!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLine: ImageVector? = null

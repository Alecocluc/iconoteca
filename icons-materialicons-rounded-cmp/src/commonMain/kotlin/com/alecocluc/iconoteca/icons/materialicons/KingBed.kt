package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KingBed: ImageVector
    get() {
        if (_KingBed != null) {
            return _KingBed!!
        }
        _KingBed = ImageVector.Builder(
            name = "KingBed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(0.51f, 1.53f)
                curveToRelative(0.1f, 0.28f, 0.36f, 0.47f, 0.66f, 0.47f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.66f, -0.47f)
                lineTo(5.67f, 17f)
                horizontalLineToRelative(12.67f)
                lineToRelative(0.51f, 1.53f)
                curveToRelative(0.09f, 0.28f, 0.35f, 0.47f, 0.65f, 0.47f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.66f, -0.47f)
                lineToRelative(0.51f, -1.53f)
                horizontalLineTo(22f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _KingBed!!
    }

@Suppress("ObjectPropertyName")
private var _KingBed: ImageVector? = null

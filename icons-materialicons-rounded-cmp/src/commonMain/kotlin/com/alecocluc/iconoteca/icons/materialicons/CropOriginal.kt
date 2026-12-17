package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CropOriginal: ImageVector
    get() {
        if (_CropOriginal != null) {
            return _CropOriginal!!
        }
        _CropOriginal = ImageVector.Builder(
            name = "CropOriginal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-1f, 16f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(-4.44f, -6.19f)
                lineToRelative(-2.35f, 3.02f)
                lineToRelative(-1.56f, -1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.78f, 0.01f)
                lineToRelative(-1.74f, 2.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.39f, 0.81f)
                horizontalLineToRelative(8.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.8f)
                lineToRelative(-2.55f, -3.39f)
                arcToRelative(0.498f, 0.498f, 0f, false, false, -0.79f, 0f)
                close()
            }
        }.build()
        return _CropOriginal!!
    }

@Suppress("ObjectPropertyName")
private var _CropOriginal: ImageVector? = null

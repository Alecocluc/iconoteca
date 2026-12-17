package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MicExternalOff: ImageVector
    get() {
        if (_MicExternalOff != null) {
            return _MicExternalOff!!
        }
        _MicExternalOff = ImageVector.Builder(
            name = "MicExternalOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, 2.42f, -1.96f)
                curveToRelative(0.94f, 0.2f, 1.58f, 1.09f, 1.58f, 2.05f)
                verticalLineToRelative(9.08f)
                lineToRelative(2f, 2f)
                verticalLineTo(6.16f)
                curveToRelative(0f, -2.08f, -1.68f, -4.03f, -3.76f, -4.15f)
                arcTo(3.993f, 3.993f, 0f, false, false, 12f, 6f)
                verticalLineToRelative(3.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(6f)
                close()
                moveToRelative(-4f, -1f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                curveToRelative(-0.62f, 0f, -1.19f, 0.19f, -1.67f, 0.5f)
                lineToRelative(4.15f, 4.15f)
                curveTo(9.8f, 6.18f, 10f, 5.61f, 10f, 5f)
                close()
                moveTo(1.39f, 2.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(5.17f, 8f)
                horizontalLineTo(5.1f)
                curveToRelative(-0.59f, 0f, -1.05f, 0.51f, -1f, 1.1f)
                lineToRelative(0.85f, 8.45f)
                curveToRelative(0.03f, 0.26f, 0.25f, 0.45f, 0.5f, 0.45f)
                horizontalLineTo(6f)
                curveToRelative(0f, 2.34f, 2.01f, 4.21f, 4.39f, 3.98f)
                curveToRelative(2.08f, -0.2f, 3.61f, -2.06f, 3.61f, -4.15f)
                verticalLineToRelative(-1f)
                lineToRelative(5.78f, 5.78f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                close()
                moveTo(12f, 17.91f)
                curveToRelative(0f, 0.96f, -0.64f, 1.86f, -1.58f, 2.05f)
                arcTo(2.01f, 2.01f, 0f, false, true, 8f, 18f)
                horizontalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.45f)
                lineToRelative(0.52f, -5.16f)
                lineTo(12f, 14.83f)
                verticalLineToRelative(3.08f)
                close()
            }
        }.build()
        return _MicExternalOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOff: ImageVector? = null

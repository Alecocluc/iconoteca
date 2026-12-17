package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Checkroom: ImageVector
    get() {
        if (_Checkroom != null) {
            return _Checkroom!!
        }
        _Checkroom = ImageVector.Builder(
            name = "Checkroom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.6f, 18.2f)
                lineTo(13f, 11.75f)
                verticalLineToRelative(-0.91f)
                arcToRelative(3.496f, 3.496f, 0f, false, false, -0.18f, -6.75f)
                curveToRelative(-1.76f, -0.4f, -3.37f, 0.53f, -4.02f, 1.98f)
                curveToRelative(-0.3f, 0.67f, 0.18f, 1.43f, 0.91f, 1.43f)
                curveToRelative(0.39f, 0f, 0.75f, -0.22f, 0.9f, -0.57f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0.84f, -0.69f, 1.52f, -1.53f, 1.5f)
                curveToRelative(-0.54f, -0.01f, -0.97f, 0.45f, -0.97f, 0.99f)
                verticalLineToRelative(1.76f)
                lineTo(2.4f, 18.2f)
                curveToRelative(-0.77f, 0.58f, -0.36f, 1.8f, 0.6f, 1.8f)
                horizontalLineToRelative(18f)
                curveToRelative(0.96f, 0f, 1.37f, -1.22f, 0.6f, -1.8f)
                close()
                moveTo(6f, 18f)
                lineToRelative(6f, -4.5f)
                lineToRelative(6f, 4.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Checkroom!!
    }

@Suppress("ObjectPropertyName")
private var _Checkroom: ImageVector? = null

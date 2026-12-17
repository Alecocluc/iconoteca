package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PartyMode: ImageVector
    get() {
        if (_PartyMode != null) {
            return _PartyMode!!
        }
        _PartyMode = ImageVector.Builder(
            name = "PartyMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(-1.24f, -1.35f)
                arcTo(1.99f, 1.99f, 0f, false, false, 14.12f, 2f)
                horizontalLineTo(9.88f)
                curveToRelative(-0.56f, 0f, -1.1f, 0.24f, -1.48f, 0.65f)
                lineTo(7.17f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8f, 3f)
                curveToRelative(1.63f, 0f, 3.06f, 0.79f, 3.98f, 2f)
                horizontalLineTo(12f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                curveToRelative(0f, 0.35f, 0.07f, 0.69f, 0.18f, 1f)
                horizontalLineTo(7.1f)
                arcTo(5.002f, 5.002f, 0f, false, true, 12f, 7f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-1.63f, 0f, -3.06f, -0.79f, -3.98f, -2f)
                horizontalLineTo(12f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                curveToRelative(0f, -0.35f, -0.07f, -0.69f, -0.18f, -1f)
                horizontalLineToRelative(2.08f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, -4.9f, 6f)
                close()
            }
        }.build()
        return _PartyMode!!
    }

@Suppress("ObjectPropertyName")
private var _PartyMode: ImageVector? = null

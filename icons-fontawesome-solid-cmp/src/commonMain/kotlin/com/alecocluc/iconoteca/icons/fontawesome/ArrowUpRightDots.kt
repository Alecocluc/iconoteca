package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowUpRightDots: ImageVector
    get() {
        if (_ArrowUpRightDots != null) {
            return _ArrowUpRightDots!!
        }
        _ArrowUpRightDots = ImageVector.Builder(
            name = "ArrowUpRightDots",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 32f)
                curveTo(78.3f, 32f, 64f, 46.3f, 64f, 64f)
                reflectiveCurveTo(78.3f, 96f, 96f, 96f)
                lineTo(114.7f, 96f)
                lineTo(9.4f, 201.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(160f, 141.3f)
                lineTo(160f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(96f, 32f)
                close()
                moveTo(403.8f, 70.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
                moveTo(279.7f, 194.2f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
                moveToRelative(162.2f, -38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, 76.2f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, -76.2f)
                close()
                moveTo(156.2f, 317.8f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
                moveToRelative(161.6f, -38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, 76.2f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, -76.2f)
                close()
                moveToRelative(86.1f, 38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
                moveTo(70.1f, 403.8f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, 76.2f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, -76.2f)
                close()
                moveToRelative(86.1f, 38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
                moveToRelative(161.6f, -38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, 76.2f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 0f, -76.2f)
                close()
                moveToRelative(86.1f, 38.1f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, 76.2f, 0f)
                arcToRelative(38.1f, 38.1f, 0f, true, false, -76.2f, 0f)
                close()
            }
        }.build()
        return _ArrowUpRightDots!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRightDots: ImageVector? = null

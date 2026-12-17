package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TransferWithinAStation: ImageVector
    get() {
        if (_TransferWithinAStation != null) {
            return _TransferWithinAStation!!
        }
        _TransferWithinAStation = ImageVector.Builder(
            name = "TransferWithinAStation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 15.5f)
                horizontalLineToRelative(-5.52f)
                verticalLineToRelative(-0.77f)
                curveToRelative(0f, -0.36f, -0.44f, -0.54f, -0.69f, -0.29f)
                lineToRelative(-1.51f, 1.52f)
                curveToRelative(-0.16f, 0.16f, -0.16f, 0.41f, 0f, 0.57f)
                lineToRelative(1.51f, 1.52f)
                curveToRelative(0.26f, 0.26f, 0.69f, 0.08f, 0.69f, -0.29f)
                verticalLineTo(17f)
                horizontalLineTo(22f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-0.28f, 4.71f)
                lineToRelative(-1.51f, -1.52f)
                arcToRelative(0.402f, 0.402f, 0f, false, false, -0.69f, 0.29f)
                verticalLineToRelative(0.77f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(5.52f)
                verticalLineToRelative(0.77f)
                curveToRelative(0f, 0.36f, 0.44f, 0.54f, 0.69f, 0.29f)
                lineToRelative(1.51f, -1.52f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, 0f, -0.58f)
                close()
                moveTo(9.5f, 5.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(5.75f, 8.9f)
                lineTo(3.23f, 21.81f)
                curveToRelative(-0.12f, 0.62f, 0.35f, 1.19f, 0.98f, 1.19f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.47f, 0f, 0.88f, -0.33f, 0.98f, -0.79f)
                lineTo(6.85f, 15f)
                lineTo(9f, 17f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5.72f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineTo(8.95f, 13.4f)
                lineToRelative(0.6f, -3f)
                arcToRelative(6.967f, 6.967f, 0f, false, false, 4.31f, 2.51f)
                curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1f)
                curveToRelative(0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f)
                arcToRelative(5.14f, 5.14f, 0f, false, true, -3.51f, -2.38f)
                lineToRelative(-0.95f, -1.6f)
                curveTo(9.35f, 6.35f, 8.7f, 6f, 8f, 6f)
                curveToRelative(-0.25f, 0f, -0.5f, 0.05f, -0.75f, 0.15f)
                lineTo(3.24f, 7.79f)
                curveTo(2.49f, 8.1f, 2f, 8.83f, 2f, 9.64f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(9.65f)
                lineToRelative(1.75f, -0.75f)
            }
        }.build()
        return _TransferWithinAStation!!
    }

@Suppress("ObjectPropertyName")
private var _TransferWithinAStation: ImageVector? = null

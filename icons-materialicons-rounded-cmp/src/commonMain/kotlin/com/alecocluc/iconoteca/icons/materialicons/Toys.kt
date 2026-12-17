package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Toys: ImageVector
    get() {
        if (_Toys != null) {
            return _Toys!!
        }
        _Toys = ImageVector.Builder(
            name = "Toys",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 14f)
                curveToRelative(0f, -1.95f, -1.4f, -3.57f, -3.25f, -3.92f)
                lineTo(17.4f, 6.05f)
                arcTo(2.978f, 2.978f, 0f, false, false, 14.56f, 4f)
                horizontalLineTo(9.44f)
                curveTo(8.15f, 4f, 7f, 4.82f, 6.6f, 6.05f)
                lineTo(5.81f, 8.4f)
                lineTo(4.41f, 7f)
                lineToRelative(0.29f, -0.29f)
                arcTo(0.996f, 0.996f, 0f, true, false, 3.29f, 5.3f)
                lineToRelative(-2f, 2f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.7f, 8.71f)
                lineToRelative(0.3f, -0.3f)
                lineToRelative(1.79f, 1.79f)
                curveTo(3.18f, 10.72f, 2f, 12.22f, 2f, 14f)
                curveToRelative(0f, 1.5f, 0.83f, 2.79f, 2.05f, 3.48f)
                arcTo(3f, 3f, 0f, false, false, 7f, 20f)
                curveToRelative(1.3f, 0f, 2.4f, -0.84f, 2.82f, -2f)
                horizontalLineToRelative(4.37f)
                curveToRelative(0.41f, 1.16f, 1.51f, 2f, 2.82f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, 2.95f, -2.52f)
                curveTo(21.17f, 16.79f, 22f, 15.5f, 22f, 14f)
                close()
                moveTo(7f, 18f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(4f, -8f)
                horizontalLineTo(7.41f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(1.1f, -3.3f)
                arcTo(1f, 1f, 0f, false, true, 9.44f, 6f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(2f, -4f)
                horizontalLineToRelative(1.56f)
                arcToRelative(1f, 1f, 0f, false, true, 0.95f, 0.68f)
                lineToRelative(1.1f, 3.32f)
                horizontalLineTo(13f)
                verticalLineTo(6f)
                close()
                moveToRelative(4f, 12f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _Toys!!
    }

@Suppress("ObjectPropertyName")
private var _Toys: ImageVector? = null

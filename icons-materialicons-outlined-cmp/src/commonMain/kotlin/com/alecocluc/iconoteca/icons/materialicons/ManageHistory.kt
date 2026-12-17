package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ManageHistory: ImageVector
    get() {
        if (_ManageHistory != null) {
            return _ManageHistory!!
        }
        _ManageHistory = ImageVector.Builder(
            name = "ManageHistory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.69f, 18.37f)
                lineToRelative(1.14f, -1f)
                lineToRelative(-1f, -1.73f)
                lineToRelative(-1.45f, 0.49f)
                curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f)
                lineTo(20f, 14f)
                horizontalLineToRelative(-2f)
                lineToRelative(-0.3f, 1.49f)
                curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f)
                lineToRelative(-1.45f, -0.49f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(1.14f, 1f)
                curveToRelative(-0.08f, 0.5f, -0.08f, 0.76f, 0f, 1.26f)
                lineToRelative(-1.14f, 1f)
                lineToRelative(1f, 1.73f)
                lineToRelative(1.45f, -0.49f)
                curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f)
                lineTo(18f, 24f)
                horizontalLineToRelative(2f)
                lineToRelative(0.3f, -1.49f)
                curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f)
                lineToRelative(1.45f, 0.49f)
                lineToRelative(1f, -1.73f)
                lineToRelative(-1.14f, -1f)
                curveToRelative(0.08f, -0.51f, 0.08f, -0.77f, 0f, -1.27f)
                close()
                moveTo(19f, 21f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveTo(11f, 7f)
                verticalLineToRelative(5.41f)
                lineToRelative(2.36f, 2.36f)
                lineToRelative(1.04f, -1.79f)
                lineToRelative(-1.4f, -1.39f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(10f, 5f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                curveTo(9.17f, 3f, 6.65f, 4.32f, 5f, 6.36f)
                verticalLineTo(4f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                horizontalLineTo(6.26f)
                arcTo(7.01f, 7.01f, 0f, false, true, 12f, 5f)
                curveToRelative(3.86f, 0f, 7f, 3.14f, 7f, 7f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-10.14f, 6.91f)
                curveToRelative(-2.99f, -0.49f, -5.35f, -2.9f, -5.78f, -5.91f)
                horizontalLineTo(3.06f)
                curveToRelative(0.5f, 4.5f, 4.31f, 8f, 8.94f, 8f)
                horizontalLineToRelative(0.07f)
                lineToRelative(-1.21f, -2.09f)
                close()
            }
        }.build()
        return _ManageHistory!!
    }

@Suppress("ObjectPropertyName")
private var _ManageHistory: ImageVector? = null

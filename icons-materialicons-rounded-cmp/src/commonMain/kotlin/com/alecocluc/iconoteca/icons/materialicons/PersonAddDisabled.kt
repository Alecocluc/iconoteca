package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PersonAddDisabled: ImageVector
    get() {
        if (_PersonAddDisabled != null) {
            return _PersonAddDisabled!!
        }
        _PersonAddDisabled = ImageVector.Builder(
            name = "PersonAddDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.48f, 11.95f)
                curveToRelative(0.17f, 0.02f, 0.34f, 0.05f, 0.52f, 0.05f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                curveToRelative(0f, 0.18f, 0.03f, 0.35f, 0.05f, 0.52f)
                lineToRelative(3.43f, 3.43f)
                close()
                moveToRelative(2.21f, 2.21f)
                lineToRelative(5.74f, 5.74f)
                curveToRelative(0.33f, -0.17f, 0.57f, -0.5f, 0.57f, -0.9f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.14f, -3.56f, -3.5f, -6.31f, -3.84f)
                close()
                moveTo(2.12f, 2.42f)
                arcTo(0.996f, 0.996f, 0f, true, false, 0.71f, 3.83f)
                lineTo(4f, 7.12f)
                verticalLineTo(10f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.88f)
                lineToRelative(2.51f, 2.51f)
                curveTo(9.19f, 15.11f, 7f, 16.3f, 7f, 18f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(8.88f)
                lineToRelative(3.29f, 3.29f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.12f, 2.42f)
                close()
                moveTo(6f, 10f)
                verticalLineToRelative(-0.88f)
                lineToRelative(0.88f, 0.88f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _PersonAddDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAddDisabled: ImageVector? = null

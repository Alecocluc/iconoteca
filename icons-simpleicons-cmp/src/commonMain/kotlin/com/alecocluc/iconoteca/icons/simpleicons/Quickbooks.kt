package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quickbooks: ImageVector
    get() {
        if (_Quickbooks != null) {
            return _Quickbooks!!
        }
        _Quickbooks = ImageVector.Builder(
            name = "Quickbooks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0.642f, 4.1335f)
                curveToRelative(0.9554f, 0f, 1.7296f, 0.776f, 1.7296f, 1.7332f)
                verticalLineToRelative(9.0667f)
                horizontalLineToRelative(1.6f)
                curveToRelative(1.614f, 0f, 2.9275f, -1.3156f, 2.9275f, -2.933f)
                curveToRelative(0f, -1.6173f, -1.3136f, -2.9333f, -2.9276f, -2.9333f)
                horizontalLineToRelative(-0.6654f)
                verticalLineTo(7.3334f)
                horizontalLineToRelative(0.6654f)
                curveToRelative(2.5722f, 0f, 4.6577f, 2.0897f, 4.6577f, 4.667f)
                curveToRelative(0f, 2.5774f, -2.0855f, 4.6666f, -4.6577f, 4.6666f)
                horizontalLineTo(12.642f)
                close()
                moveTo(7.9837f, 7.333f)
                horizontalLineToRelative(3.3291f)
                verticalLineToRelative(12.533f)
                curveToRelative(-0.9555f, 0f, -1.73f, -0.7759f, -1.73f, -1.7332f)
                verticalLineTo(9.0662f)
                horizontalLineTo(7.9837f)
                curveToRelative(-1.6146f, 0f, -2.9277f, 1.316f, -2.9277f, 2.9334f)
                curveToRelative(0f, 1.6175f, 1.3131f, 2.9333f, 2.9277f, 2.9333f)
                horizontalLineToRelative(0.6654f)
                verticalLineToRelative(1.7332f)
                horizontalLineToRelative(-0.6654f)
                curveToRelative(-2.5725f, 0f, -4.6577f, -2.0892f, -4.6577f, -4.6665f)
                curveToRelative(0f, -2.5771f, 2.0852f, -4.6666f, 4.6577f, -4.6666f)
                close()
            }
        }.build()
        return _Quickbooks!!
    }

@Suppress("ObjectPropertyName")
private var _Quickbooks: ImageVector? = null

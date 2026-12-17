package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MobileScreenShare: ImageVector
    get() {
        if (_MobileScreenShare != null) {
            return _MobileScreenShare!!
        }
        _MobileScreenShare = ImageVector.Builder(
            name = "MobileScreenShare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 1f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.85f, -1.99f, 1.95f)
                verticalLineToRelative(18f)
                curveTo(5.01f, 22.05f, 5.9f, 23f, 7f, 23f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.95f, 2f, -2.05f)
                verticalLineToRelative(-18f)
                curveTo(19f, 1.85f, 18.1f, 1f, 17f, 1f)
                close()
                moveToRelative(0f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-4.2f, -5.76f)
                verticalLineToRelative(1.75f)
                lineTo(16f, 12f)
                lineToRelative(-3.2f, -2.98f)
                verticalLineToRelative(1.7f)
                curveToRelative(-3.11f, 0.43f, -4.35f, 2.56f, -4.8f, 4.7f)
                curveToRelative(1.11f, -1.5f, 2.58f, -2.18f, 4.8f, -2.18f)
                close()
            }
        }.build()
        return _MobileScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _MobileScreenShare: ImageVector? = null

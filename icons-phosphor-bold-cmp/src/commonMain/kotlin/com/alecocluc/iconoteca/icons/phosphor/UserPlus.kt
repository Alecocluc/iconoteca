package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserPlus: ImageVector
    get() {
        if (_UserPlus != null) {
            return _UserPlus!!
        }
        _UserPlus = ImageVector.Builder(
            name = "UserPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 136f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                arcTo(12f, 12f, 0f, false, true, 256f, 136f)
                close()
                moveToRelative(-54.81f, 56.28f)
                arcToRelative(12f, 12f, 0f, true, true, -18.38f, 15.44f)
                curveTo(169.12f, 191.42f, 145f, 172f, 108f, 172f)
                curveToRelative(-28.89f, 0f, -55.46f, 12.68f, -74.81f, 35.72f)
                arcToRelative(12f, 12f, 0f, false, true, -18.38f, -15.44f)
                arcTo(124.08f, 124.08f, 0f, false, true, 63.5f, 156.53f)
                arcToRelative(72f, 72f, 0f, true, true, 89f, 0f)
                arcTo(124f, 124f, 0f, false, true, 201.19f, 192.28f)
                close()
                moveTo(108f, 148f)
                arcToRelative(48f, 48f, 0f, true, false, -48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 108f, 148f)
                close()
            }
        }.build()
        return _UserPlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserPlus: ImageVector? = null

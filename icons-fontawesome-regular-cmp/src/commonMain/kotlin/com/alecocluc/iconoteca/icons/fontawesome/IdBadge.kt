package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.IdBadge: ImageVector
    get() {
        if (_IdBadge != null) {
            return _IdBadge!!
        }
        _IdBadge = ImageVector.Builder(
            name = "IdBadge",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                lineToRelative(-64f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(256f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveTo(160f, 320f)
                lineToRelative(64f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(96f, 416f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                close()
                moveToRelative(-24f, -96f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
            }
        }.build()
        return _IdBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdBadge: ImageVector? = null

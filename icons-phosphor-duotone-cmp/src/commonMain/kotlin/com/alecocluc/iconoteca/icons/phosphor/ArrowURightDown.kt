package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowURightDown: ImageVector
    get() {
        if (_ArrowURightDown != null) {
            return _ArrowURightDown!!
        }
        _ArrowURightDown = ImageVector.Builder(
            name = "ArrowURightDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 176f)
                lineToRelative(-48f, 48f)
                lineToRelative(-48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.39f, 172.94f)
                arcTo(8f, 8f, 0f, false, false, 216f, 168f)
                horizontalLineTo(176f)
                verticalLineTo(88f)
                arcTo(64f, 64f, 0f, false, false, 48f, 88f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                verticalLineToRelative(80f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, false, 223.39f, 172.94f)
                close()
                moveTo(168f, 212.69f)
                lineTo(139.31f, 184f)
                horizontalLineToRelative(57.38f)
                close()
            }
        }.build()
        return _ArrowURightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightDown: ImageVector? = null

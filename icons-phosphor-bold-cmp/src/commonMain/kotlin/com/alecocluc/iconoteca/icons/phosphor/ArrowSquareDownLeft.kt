package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareDownLeft: ImageVector
    get() {
        if (_ArrowSquareDownLeft != null) {
            return _ArrowSquareDownLeft!!
        }
        _ArrowSquareDownLeft = ImageVector.Builder(
            name = "ArrowSquareDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(84f, 160f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(19f)
                lineToRelative(43.51f, -43.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(125f, 148f)
                horizontalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 160f)
                close()
            }
        }.build()
        return _ArrowSquareDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareDownLeft: ImageVector? = null

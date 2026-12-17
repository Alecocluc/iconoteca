package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowSquareOut: ImageVector
    get() {
        if (_ArrowSquareOut != null) {
            return _ArrowSquareOut!!
        }
        _ArrowSquareOut = ImageVector.Builder(
            name = "ArrowSquareOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(54.49f)
                lineToRelative(-69.75f, 69.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(201.51f, 46f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(-38f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 80f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(136f)
                arcTo(6f, 6f, 0f, false, false, 184f, 130f)
                close()
            }
        }.build()
        return _ArrowSquareOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareOut: ImageVector? = null

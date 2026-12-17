package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CommentBank: ImageVector
    get() {
        if (_CommentBank != null) {
            return _CommentBank!!
        }
        _CommentBank = ImageVector.Builder(
            name = "CommentBank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2f)
                verticalLineToRelative(20f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(17f, 11f)
                lineToRelative(-2.5f, -1.5f)
                lineTo(14f, 13f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _CommentBank!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBank: ImageVector? = null

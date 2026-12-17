package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BookmarkAdded: ImageVector
    get() {
        if (_BookmarkAdded != null) {
            return _BookmarkAdded!!
        }
        _BookmarkAdded = ImageVector.Builder(
            name = "BookmarkAdded",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, 5f, 7.9f)
                verticalLineToRelative(8.58f)
                curveToRelative(0f, 0.72f, -0.73f, 1.2f, -1.39f, 0.92f)
                lineTo(12f, 18f)
                lineToRelative(-5.61f, 2.4f)
                arcTo(0.994f, 0.994f, 0f, false, true, 5f, 19.48f)
                verticalLineTo(5f)
                close()
                moveToRelative(17.07f, -1.66f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-3.54f, 3.54f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.41f, -1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(2.83f, -2.83f)
                curveToRelative(0.39f, -0.4f, 1.02f, -0.4f, 1.41f, -0.01f)
                close()
            }
        }.build()
        return _BookmarkAdded!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdded: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectObjectSkew24: ImageVector
    get() {
        if (_SelectObjectSkew24 != null) {
            return _SelectObjectSkew24!!
        }
        _SelectObjectSkew24 = ImageVector.Builder(
            name = "SelectObjectSkew24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.59f, 6.41f)
                arcTo(2f, 2f, 0f, false, false, 22f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -3.41f, 1.41f)
                close()
                moveTo(14.27f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 3.46f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -3.46f, 2f)
                close()
                moveTo(4f, 21f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveTo(6.59f, 6.41f)
                arcTo(2f, 2f, 0f, false, false, 10f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, 3.41f)
                close()
                moveToRelative(-2.77f, 9.6f)
                lineToRelative(2.44f, -8.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 1.92f, 0.54f)
                lineToRelative(-2.44f, 8.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -1.92f, -0.54f)
                close()
                moveTo(17.17f, 6f)
                horizontalLineToRelative(-6.34f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(6.34f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-4f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -2f)
                horizontalLineTo(6.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(6.34f)
                close()
                moveToRelative(2.65f, -4f)
                lineToRelative(2.44f, -8.55f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 1.92f, 0.54f)
                lineToRelative(-2.44f, 8.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -1.92f, -0.54f)
                close()
            }
        }.build()
        return _SelectObjectSkew24!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkew24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SelectObjectSkew24: ImageVector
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
                moveTo(18.88f, 6.66f)
                arcToRelative(2f, 2f, 0f, false, false, 1.33f, 0.33f)
                arcToRelative(2f, 2f, 0f, true, false, -1.33f, -0.33f)
                close()
                moveTo(14f, 19f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
                moveTo(4f, 21f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveTo(6.88f, 6.66f)
                arcToRelative(2f, 2f, 0f, false, false, 3f, -0.97f)
                arcToRelative(2f, 2f, 0f, true, false, -3f, 0.97f)
                close()
                moveToRelative(-0.4f, 0.93f)
                lineTo(4.08f, 16f)
                curveToRelative(0.52f, 0.01f, 1.01f, 0.16f, 1.44f, 0.41f)
                lineTo(7.92f, 8f)
                arcToRelative(2.98f, 2.98f, 0f, false, true, -1.44f, -0.41f)
                close()
                moveTo(17.1f, 5.75f)
                horizontalLineToRelative(-6.18f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(6.18f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-4f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(6.91f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(6.18f)
                close()
                moveTo(16.08f, 16f)
                lineToRelative(2.4f, -8.41f)
                curveToRelative(0.43f, 0.25f, 0.92f, 0.4f, 1.44f, 0.4f)
                lineToRelative(-2.4f, 8.42f)
                curveToRelative(-0.43f, -0.25f, -0.92f, -0.4f, -1.44f, -0.4f)
                close()
            }
        }.build()
        return _SelectObjectSkew24!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkew24: ImageVector? = null

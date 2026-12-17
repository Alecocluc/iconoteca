package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoProhibited16: ImageVector
    get() {
        if (_VideoProhibited16 != null) {
            return _VideoProhibited16!!
        }
        _VideoProhibited16 = ImageVector.Builder(
            name = "VideoProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2.1f, 7.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveTo(8.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.5f, 2.29f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 5.6f)
                verticalLineToRelative(-0.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcTo(3.48f, 3.48f, 0f, false, false, 4.5f, 7f)
                close()
                moveToRelative(9.54f, -2.78f)
                curveToRelative(0.82f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
                lineTo(11.9f, 10.3f)
                lineToRelative(0.02f, -0.28f)
                verticalLineTo(5.98f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, -0.02f, -0.28f)
                lineToRelative(2.14f, -1.48f)
                close()
            }
        }.build()
        return _VideoProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicProhibited16: ImageVector
    get() {
        if (_MicProhibited16 != null) {
            return _MicProhibited16!!
        }
        _MicProhibited16 = ImageVector.Builder(
            name = "MicProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.83f, 0.4f, 1.56f, 1.02f, 2.02f)
                curveToRelative(0.04f, -0.41f, 0.12f, -0.8f, 0.24f, -1.18f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 8f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(1.1f)
                curveToRelative(0.32f, -0.16f, 0.65f, -0.3f, 1f, -0.4f)
                verticalLineToRelative(-0.7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 2f)
                close()
                moveToRelative(-1.46f, 9.18f)
                curveToRelative(0.05f, 0.4f, 0.14f, 0.8f, 0.28f, 1.16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.04f, 3.18f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(2.4f, 2.8f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.9f, 4.9f)
                close()
                moveToRelative(-0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
            }
        }.build()
        return _MicProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoProhibited16: ImageVector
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
                moveTo(9.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 5.5f)
                verticalLineToRelative(0.13f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.82f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
                lineTo(12f, 10.38f)
                verticalLineToRelative(0.12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 13f)
                horizontalLineToRelative(-0.1f)
                curveToRelative(0.17f, -0.33f, 0.3f, -0.67f, 0.4f, -1.03f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 10.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.47f, 1.2f)
                curveToRelative(-0.36f, 0.1f, -0.7f, 0.23f, -1.03f, 0.4f)
                verticalLineToRelative(-0.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcTo(3.48f, 3.48f, 0f, false, false, 4.5f, 7f)
                close()
                moveTo(15f, 5.25f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(12f, 6.85f)
                verticalLineToRelative(2.3f)
                lineToRelative(2.6f, 1.8f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _VideoProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited16: ImageVector? = null

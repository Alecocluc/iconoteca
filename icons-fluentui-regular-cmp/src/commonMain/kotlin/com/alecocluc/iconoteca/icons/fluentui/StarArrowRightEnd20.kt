package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarArrowRightEnd20: ImageVector
    get() {
        if (_StarArrowRightEnd20 != null) {
            return _StarArrowRightEnd20!!
        }
        _StarArrowRightEnd20 = ImageVector.Builder(
            name = "StarArrowRightEnd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.9f, 2.56f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(7.17f, 6.45f)
                lineToRelative(-4.31f, 0.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.03f)
                lineToRelative(-0.74f, 4.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineToRelative(3.05f, -1.6f)
                arcToRelative(5.44f, 5.44f, 0f, false, true, -0.17f, -1.03f)
                lineToRelative(-3.35f, 1.75f)
                lineToRelative(0.74f, -4.28f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, -0.88f)
                lineTo(3f, 8.06f)
                lineToRelative(4.32f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, false, 0.75f, -0.54f)
                lineTo(10f, 2.99f)
                lineToRelative(1.93f, 3.9f)
                curveToRelative(0.15f, 0.3f, 0.43f, 0.5f, 0.75f, 0.54f)
                lineToRelative(4.32f, 0.63f)
                lineToRelative(-0.85f, 0.82f)
                curveToRelative(0.35f, 0.11f, 0.69f, 0.25f, 1f, 0.42f)
                lineToRelative(0.55f, -0.53f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, -1.7f)
                lineToRelative(-4.31f, -0.62f)
                lineToRelative(-1.93f, -3.9f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-4.15f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(15.29f, 15f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _StarArrowRightEnd20!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowRightEnd20: ImageVector? = null

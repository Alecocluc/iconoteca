package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AttachArrowRight20: ImageVector
    get() {
        if (_AttachArrowRight20 != null) {
            return _AttachArrowRight20!!
        }
        _AttachArrowRight20 = ImageVector.Builder(
            name = "AttachArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.83f, 10.48f)
                lineToRelative(5.65f, -5.65f)
                arcTo(3f, 3f, 0f, false, true, 14.79f, 9f)
                curveToRelative(0.4f, 0.02f, 0.78f, 0.08f, 1.14f, 0.18f)
                arcToRelative(4f, 4f, 0f, false, false, -6.14f, -5.07f)
                lineTo(4.12f, 9.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                close()
                moveTo(8f, 15.78f)
                lineToRelative(1f, -0.99f)
                curveToRelative(0.02f, 0.42f, 0.09f, 0.83f, 0.2f, 1.21f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3.53f, -3.54f)
                lineToRelative(6.01f, -6.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-6f, 6.02f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8f, 15.79f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _AttachArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _AttachArrowRight20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AttachArrowRight20: ImageVector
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
                moveToRelative(5.28f, 10.6f)
                lineToRelative(5.3f, -5.3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14.65f, 9f)
                curveToRelative(0.56f, 0.02f, 1.1f, 0.12f, 1.6f, 0.29f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -6.73f, -5.05f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.07f)
                close()
                moveToRelative(2.83f, 4.96f)
                lineToRelative(0.9f, -0.9f)
                curveToRelative(0.01f, 0.63f, 0.13f, 1.22f, 0.34f, 1.78f)
                lineToRelative(-0.18f, 0.18f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.89f, -3.89f)
                lineToRelative(5.66f, -5.66f)
                arcTo(0.75f, 0.75f, 0f, true, true, 12f, 8.13f)
                lineTo(6.34f, 13.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, 1.77f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _AttachArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _AttachArrowRight20: ImageVector? = null

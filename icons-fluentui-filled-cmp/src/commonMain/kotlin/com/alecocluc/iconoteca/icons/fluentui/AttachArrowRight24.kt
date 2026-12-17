package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AttachArrowRight24: ImageVector
    get() {
        if (_AttachArrowRight24 != null) {
            return _AttachArrowRight24!!
        }
        _AttachArrowRight24 = ImageVector.Builder(
            name = "AttachArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 4.64f, 9.8f)
                arcToRelative(6.45f, 6.45f, 0f, false, false, -2.07f, -0.71f)
                lineToRelative(0.23f, -0.23f)
                lineToRelative(0.16f, -0.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.75f, -5.55f)
                lineToRelative(-0.16f, 0.16f)
                lineToRelative(-0.02f, 0.01f)
                lineToRelative(-9.32f, 9.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                lineTo(11.6f, 3.9f)
                lineToRelative(0.05f, -0.04f)
                arcTo(5.98f, 5.98f, 0f, false, true, 16f, 2f)
                close()
                moveTo(11.1f, 18.57f)
                curveToRelative(0.12f, 0.75f, 0.37f, 1.45f, 0.73f, 2.1f)
                lineToRelative(-0.34f, 0.34f)
                lineToRelative(-0.05f, 0.04f)
                lineToRelative(-0.06f, 0.05f)
                arcToRelative(3.71f, 3.71f, 0f, false, true, -6.15f, -2.82f)
                curveToRelative(0f, -0.9f, 0.33f, -1.76f, 0.9f, -2.42f)
                lineToRelative(0.15f, -0.17f)
                horizontalLineToRelative(0.01f)
                lineToRelative(7.3f, -7.31f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.41f)
                lineTo(7.7f, 17.1f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 2.29f, 2.55f)
                lineToRelative(0.12f, -0.1f)
                lineToRelative(0.99f, -0.98f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _AttachArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _AttachArrowRight24: ImageVector? = null

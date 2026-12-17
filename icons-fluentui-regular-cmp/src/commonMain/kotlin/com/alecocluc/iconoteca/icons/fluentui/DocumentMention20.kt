package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentMention20: ImageVector
    get() {
        if (_DocumentMention20 != null) {
            return _DocumentMention20!!
        }
        _DocumentMention20 = ImageVector.Builder(
            name = "DocumentMention20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5.08f)
                curveToRelative(0.33f, -0.05f, 0.66f, -0.08f, 1f, -0.08f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3.34f)
                curveToRelative(-0.12f, 0.35f, -0.28f, 0.68f, -0.46f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveTo(5f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 1.33f, 7.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, 0.95f)
                arcTo(5f, 5f, 0f, true, true, 10f, 15f)
                curveToRelative(0f, 1.45f, -0.9f, 2.44f, -1.97f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.6f, -0.84f)
                curveToRelative(-0.4f, 0.5f, -0.99f, 0.84f, -1.68f, 0.84f)
                curveToRelative(-1.3f, 0f, -2.25f, -1.18f, -2.25f, -2.5f)
                reflectiveCurveToRelative(0.95f, -2.5f, 2.25f, -2.5f)
                curveToRelative(0.48f, 0f, 0.9f, 0.16f, 1.26f, 0.42f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 13f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.62f, 0.16f, 1f, 0.35f, 1.22f)
                curveToRelative(0.18f, 0.2f, 0.4f, 0.29f, 0.62f, 0.28f)
                curveTo(8.4f, 16.47f, 9f, 16.05f, 9f, 15f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(-0.25f, 5.5f)
                curveTo(5.38f, 16.5f, 6f, 15.9f, 6f, 15f)
                reflectiveCurveToRelative(-0.62f, -1.5f, -1.25f, -1.5f)
                reflectiveCurveToRelative(-1.25f, 0.6f, -1.25f, 1.5f)
                reflectiveCurveToRelative(0.62f, 1.5f, 1.25f, 1.5f)
                close()
            }
        }.build()
        return _DocumentMention20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMention20: ImageVector? = null

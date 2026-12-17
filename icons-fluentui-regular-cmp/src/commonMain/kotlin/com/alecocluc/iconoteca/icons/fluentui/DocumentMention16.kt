package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentMention16: ImageVector
    get() {
        if (_DocumentMention16 != null) {
            return _DocumentMention16!!
        }
        _DocumentMention16 = ImageVector.Builder(
            name = "DocumentMention16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.2f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.5f)
                curveToRelative(-0.46f, 0.6f, -1.18f, 1f, -2f, 1f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.65f, 1.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.59f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.8f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.2f)
                lineTo(11.8f, 5f)
                close()
                moveTo(4.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcTo(4.5f, 4.5f, 0f, true, true, 9f, 11.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.17f, 1.03f)
                curveToRelative(-0.4f, 0.44f, -0.96f, 0.72f, -1.58f, 0.72f)
                curveTo(3.01f, 14f, 2f, 12.88f, 2f, 11.5f)
                reflectiveCurveTo(3f, 9f, 4.25f, 9f)
                curveToRelative(0.46f, 0f, 0.9f, 0.16f, 1.26f, 0.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.07f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4.5f, 8f)
                close()
                moveToRelative(-0.25f, 5f)
                curveToRelative(0.6f, 0f, 1.25f, -0.57f, 1.25f, -1.5f)
                reflectiveCurveTo(4.84f, 10f, 4.25f, 10f)
                curveToRelative(-0.6f, 0f, -1.25f, 0.57f, -1.25f, 1.5f)
                reflectiveCurveTo(3.66f, 13f, 4.25f, 13f)
                close()
            }
        }.build()
        return _DocumentMention16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMention16: ImageVector? = null

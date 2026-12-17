package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NotionLogo: ImageVector
    get() {
        if (_NotionLogo != null) {
            return _NotionLogo!!
        }
        _NotionLogo = ImageVector.Builder(
            name = "NotionLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineTo(184.64f)
                lineTo(109.26f, 45.11f)
                arcTo(6f, 6f, 0f, false, false, 104f, 42f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(58f)
                verticalLineTo(202f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(70f)
                verticalLineTo(71.36f)
                lineToRelative(76.74f, 139.53f)
                arcTo(6f, 6f, 0f, false, false, 152f, 214f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(54f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(74.15f, 54f)
                horizontalLineToRelative(26.3f)
                lineToRelative(81.4f, 148f)
                horizontalLineToRelative(-26.3f)
                close()
            }
        }.build()
        return _NotionLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NotionLogo: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NotionLogo: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineTo(192.43f)
                lineTo(107.5f, 46.07f)
                arcTo(4f, 4f, 0f, false, false, 104f, 44f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(60f)
                verticalLineTo(204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(68f)
                verticalLineTo(63.57f)
                lineToRelative(80.5f, 146.36f)
                arcTo(4f, 4f, 0f, false, false, 152f, 212f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(52f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(70.77f, 52f)
                horizontalLineToRelative(30.86f)
                lineToRelative(83.6f, 152f)
                horizontalLineTo(154.37f)
                close()
            }
        }.build()
        return _NotionLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NotionLogo: ImageVector? = null

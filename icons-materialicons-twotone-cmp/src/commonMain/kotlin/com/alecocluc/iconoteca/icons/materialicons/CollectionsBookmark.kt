package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CollectionsBookmark: ImageVector
    get() {
        if (_CollectionsBookmark != null) {
            return _CollectionsBookmark!!
        }
        _CollectionsBookmark = ImageVector.Builder(
            name = "CollectionsBookmark",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 4f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(9f)
                lineToRelative(-3f, -2.25f)
                lineTo(13f, 13f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 22f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(18f, -6f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                close()
                moveTo(15f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                lineToRelative(-1f, -0.75f)
                lineTo(15f, 9f)
                verticalLineTo(4f)
                close()
                moveTo(8f, 4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(9f)
                lineToRelative(3f, -2.25f)
                lineTo(19f, 13f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(12f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _CollectionsBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsBookmark: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CollectionsEmpty16: ImageVector
    get() {
        if (_CollectionsEmpty16 != null) {
            return _CollectionsEmpty16!!
        }
        _CollectionsEmpty16 = ImageVector.Builder(
            name = "CollectionsEmpty16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1.1f, 5.18f)
                lineToRelative(1.03f, 3.87f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 10.85f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2.35f)
                lineToRelative(-0.57f, -2.15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.72f, 1.1f)
                lineTo(2.85f, 2.12f)
                close()
                moveTo(6f, 8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _CollectionsEmpty16!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsEmpty16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CollectionsEmpty20: ImageVector
    get() {
        if (_CollectionsEmpty20 != null) {
            return _CollectionsEmpty20!!
        }
        _CollectionsEmpty20 = ImageVector.Builder(
            name = "CollectionsEmpty20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.34f)
                verticalLineToRelative(6.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.34f, 2.5f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.66f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.34f, 7f)
                horizontalLineToRelative(6.16f)
                close()
                moveToRelative(-2.84f, -3.3f)
                lineToRelative(0.05f, 0.15f)
                lineToRelative(0.57f, 2.15f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 2.82f)
                verticalLineTo(14.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.31f, -1.68f)
                lineToRelative(-0.05f, -0.18f)
                lineToRelative(-1.56f, -5.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.62f, -3f)
                lineToRelative(0.15f, -0.05f)
                lineToRelative(5.8f, -1.56f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.96f, 1.46f)
                lineToRelative(0.05f, 0.16f)
                close()
            }
        }.build()
        return _CollectionsEmpty20!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsEmpty20: ImageVector? = null

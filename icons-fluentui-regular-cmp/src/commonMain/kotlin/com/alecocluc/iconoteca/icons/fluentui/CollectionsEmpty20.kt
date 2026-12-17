package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CollectionsEmpty20: ImageVector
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
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(6.14f)
                curveToRelative(0f, 0.78f, 0.6f, 1.42f, 1.36f, 1.5f)
                horizontalLineToRelative(6.14f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineToRelative(-0.14f)
                close()
                moveToRelative(-2.84f, -4.3f)
                lineToRelative(0.05f, 0.15f)
                lineToRelative(0.57f, 2.15f)
                horizontalLineToRelative(-1.03f)
                lineToRelative(-0.5f, -1.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.7f, -1.09f)
                lineToRelative(-0.14f, 0.03f)
                lineTo(4.1f, 4.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.09f, 1.7f)
                lineToRelative(0.03f, 0.14f)
                lineToRelative(1.55f, 5.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.4f, 1.1f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.31f, -1.67f)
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

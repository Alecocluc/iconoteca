package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOn16: ImageVector
    get() {
        if (_AlertOn16 != null) {
            return _AlertOn16!!
        }
        _AlertOn16 = ImageVector.Builder(
            name = "AlertOn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.58f, 2.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.14f)
                lineToRelative(1.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, 0.84f)
                lineToRelative(-1.5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, -0.7f)
                close()
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-0.96f, -2.4f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 12.5f)
                arcTo(2f, 2f, 0f, false, true, 6.06f, 13f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 8f, 14.5f)
                close()
                moveToRelative(6.72f, -12.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0.84f)
                lineToRelative(-1.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, -0.84f)
                lineToRelative(1.5f, -1f)
                close()
                moveTo(0f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(15.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _AlertOn16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOn16: ImageVector? = null

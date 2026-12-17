package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLock28: ImageVector
    get() {
        if (_DocumentLock28 != null) {
            return _DocumentLock28!!
        }
        _DocumentLock28 = ImageVector.Builder(
            name = "DocumentLock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(11.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -2.4f, 2.4f)
                horizontalLineToRelative(-7.77f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, -1f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, -2.96f)
                verticalLineTo(17f)
                arcTo(4f, 4f, 0f, false, false, 4f, 15.06f)
                verticalLineTo(4.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 6.4f, 2f)
                horizontalLineTo(14f)
                close()
                moveToRelative(1.5f, 0.48f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(-0.09f, -0.13f, -0.2f, -0.25f, -0.3f, -0.37f)
                lineTo(15.75f, 2.7f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -0.26f, -0.22f)
                close()
                moveTo(4.5f, 18f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(1f)
                close()
                moveTo(6f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(3f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _DocumentLock28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLock28: ImageVector? = null

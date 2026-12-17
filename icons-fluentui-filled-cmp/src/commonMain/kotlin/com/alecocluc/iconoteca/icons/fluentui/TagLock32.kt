package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagLock32: ImageVector
    get() {
        if (_TagLock32 != null) {
            return _TagLock32!!
        }
        _TagLock32 = ImageVector.Builder(
            name = "TagLock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.64f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(7.81f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(7.82f)
                curveToRelative(0f, 0.86f, -0.34f, 1.69f, -0.95f, 2.3f)
                lineToRelative(-0.52f, 0.51f)
                arcToRelative(5f, 5f, 0f, false, false, -9.45f, 1.23f)
                arcTo(4f, 4f, 0f, false, false, 15f, 22f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.29f, 0.03f, 0.57f, 0.09f, 0.84f)
                curveToRelative(-1.13f, 0.37f, -2.42f, 0.1f, -3.32f, -0.8f)
                lineToRelative(-7.81f, -7.81f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(15.64f, 3.95f)
                close()
                moveTo(23f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-3.5f, 8.5f)
                horizontalLineTo(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(2f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(19f)
                close()
                moveToRelative(3.5f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _TagLock32!!
    }

@Suppress("ObjectPropertyName")
private var _TagLock32: ImageVector? = null

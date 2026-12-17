package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadingListAdd24: ImageVector
    get() {
        if (_ReadingListAdd24 != null) {
            return _ReadingListAdd24!!
        }
        _ReadingListAdd24 = ImageVector.Builder(
            name = "ReadingListAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.4f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.36f, 0.4f, 0.4f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.6f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                horizontalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.4f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                verticalLineToRelative(-0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                horizontalLineToRelative(-0.09f)
                close()
                moveToRelative(-6.48f, 4f)
                curveToRelative(0.05f, 0.7f, 0.22f, 1.38f, 0.48f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(4.14f)
                close()
                moveToRelative(0.48f, -3f)
                curveToRelative(-0.26f, 0.62f, -0.43f, 1.3f, -0.48f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(7.62f)
                close()
                moveToRelative(2.54f, -3f)
                curveToRelative(-0.81f, 0.51f, -1.5f, 1.2f, -2.02f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(7.16f)
                close()
                moveTo(6f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.78f, 1.87f)
                arcToRelative(1f, 1f, 0f, false, true, -1.8f, 0.86f)
                lineToRelative(-0.05f, -0.1f)
                arcTo(1f, 1f, 0f, true, false, 6f, 9f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(14f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                close()
            }
        }.build()
        return _ReadingListAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingListAdd24: ImageVector? = null

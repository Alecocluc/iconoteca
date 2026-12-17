package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentRibbon32: ImageVector
    get() {
        if (_DocumentRibbon32 != null) {
            return _DocumentRibbon32!!
        }
        _DocumentRibbon32 = ImageVector.Builder(
            name = "DocumentRibbon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8.96f)
                curveToRelative(0.63f, -0.24f, 1.3f, -0.4f, 2f, -0.44f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(10.83f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.12f)
                lineTo(20.3f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 18.17f, 2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(16.59f, 8f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.41f)
                lineTo(24.59f, 10f)
                close()
                moveTo(7f, 15.02f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -5f, 5.48f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 5f, -5.48f)
                close()
                moveTo(4.44f, 30.86f)
                arcTo(0.95f, 0.95f, 0f, false, true, 3f, 30.05f)
                verticalLineToRelative(-4.52f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 9f, 0f)
                verticalLineToRelative(4.52f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -1.44f, 0.81f)
                lineTo(7.5f, 29f)
                lineToRelative(-3.06f, 1.86f)
                close()
            }
        }.build()
        return _DocumentRibbon32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon32: ImageVector? = null

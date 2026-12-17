package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentRibbon32: ImageVector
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
                moveTo(17f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(-5.9f)
                arcTo(7f, 7f, 0f, false, false, 5f, 13.96f)
                verticalLineTo(5.01f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-6.5f, 24.55f)
                arcToRelative(6.76f, 6.76f, 0f, false, false, 1.5f, -1.02f)
                verticalLineToRelative(4.52f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -1.44f, 0.81f)
                lineTo(7.5f, 29f)
                lineToRelative(-3.06f, 1.86f)
                arcTo(0.95f, 0.95f, 0f, false, true, 3f, 30.05f)
                verticalLineToRelative(-4.52f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 4.49f, 1.72f)
                horizontalLineToRelative(0.02f)
                curveToRelative(1.07f, 0f, 2.09f, -0.25f, 2.99f, -0.7f)
                close()
                moveToRelative(-3f, -0.55f)
                arcTo(5.48f, 5.48f, 0f, false, true, 2f, 20.5f)
                arcTo(5.5f, 5.5f, 0f, true, true, 7.5f, 26f)
                close()
                moveTo(19f, 2.12f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6.88f)
                arcToRelative(3f, 3f, 0f, false, false, -0.76f, -1.3f)
                lineTo(20.3f, 2.89f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2.12f)
                close()
            }
        }.build()
        return _DocumentRibbon32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon32: ImageVector? = null

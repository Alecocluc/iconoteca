package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WrenchScrewdriver32: ImageVector
    get() {
        if (_WrenchScrewdriver32 != null) {
            return _WrenchScrewdriver32!!
        }
        _WrenchScrewdriver32 = ImageVector.Builder(
            name = "WrenchScrewdriver32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.07f, 3.63f)
                arcTo(1f, 1f, 0f, false, true, 22f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, 0.63f)
                lineToRelative(1f, 2.5f)
                curveToRelative(0.1f, 0.24f, 0.1f, 0.5f, 0f, 0.74f)
                lineTo(26f, 9.2f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineTo(18f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.2f)
                lineToRelative(-0.93f, -2.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -0.74f)
                lineToRelative(1f, -2.5f)
                close()
                moveToRelative(-12.5f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.43f, 0.81f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(4.34f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -0.94f)
                arcTo(7f, 7f, 0f, false, true, 13f, 16.33f)
                verticalLineTo(26f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-9.67f)
                arcTo(7f, 7f, 0f, false, true, 7.67f, 3.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0.12f)
                close()
                moveTo(18f, 22f)
                verticalLineToRelative(1.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                verticalLineTo(22f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _WrenchScrewdriver32!!
    }

@Suppress("ObjectPropertyName")
private var _WrenchScrewdriver32: ImageVector? = null

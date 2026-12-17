package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HardDrive28: ImageVector
    get() {
        if (_HardDrive28 != null) {
            return _HardDrive28!!
        }
        _HardDrive28 = ImageVector.Builder(
            name = "HardDrive28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.53f, 6.44f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.95f, 5f)
                horizontalLineToRelative(10.1f)
                curveToRelative(1.02f, 0f, 1.95f, 0.55f, 2.43f, 1.44f)
                lineToRelative(3.95f, 7.31f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0.57f, 2f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 23f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 20.25f)
                verticalLineToRelative(-4.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 0.57f, -2f)
                lineToRelative(3.96f, -7.3f)
                close()
                moveToRelative(13.63f, 0.72f)
                curveToRelative(-0.22f, -0.4f, -0.64f, -0.66f, -1.1f, -0.66f)
                horizontalLineTo(8.95f)
                curveToRelative(-0.46f, 0f, -0.88f, 0.25f, -1.1f, 0.66f)
                lineTo(4.69f, 13f)
                horizontalLineToRelative(18.63f)
                lineToRelative(-3.16f, -5.84f)
                close()
                moveTo(3.58f, 15.33f)
                curveToRelative(-0.05f, 0.22f, -0.08f, 0.45f, -0.08f, 0.68f)
                verticalLineToRelative(4.24f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(18.5f)
                curveToRelative(0.7f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-4.24f)
                curveToRelative(0f, -0.23f, -0.02f, -0.46f, -0.07f, -0.68f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.18f, -0.83f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.54f, 0f, -1f, 0.35f, -1.17f, 0.83f)
                close()
                moveTo(21f, 19.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _HardDrive28!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive28: ImageVector? = null

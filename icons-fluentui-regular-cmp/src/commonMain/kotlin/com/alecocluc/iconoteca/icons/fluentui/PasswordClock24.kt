package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PasswordClock24: ImageVector
    get() {
        if (_PasswordClock24 != null) {
            return _PasswordClock24!!
        }
        _PasswordClock24 = ImageVector.Builder(
            name = "PasswordClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 13f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(20f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0.25f, -10f)
                curveTo(20.55f, 5f, 22f, 6.46f, 22f, 8.25f)
                verticalLineToRelative(5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.5f, -0.87f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(0f, 0.52f, 0.07f, 1.02f, 0.2f, 1.5f)
                horizontalLineTo(5.26f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-7.5f)
                curveTo(2f, 6.45f, 3.45f, 5f, 5.25f, 5f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(7.72f, 10.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(7f, 13.06f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(0.72f, -0.72f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(0.72f, -0.72f)
                close()
            }
        }.build()
        return _PasswordClock24!!
    }

@Suppress("ObjectPropertyName")
private var _PasswordClock24: ImageVector? = null

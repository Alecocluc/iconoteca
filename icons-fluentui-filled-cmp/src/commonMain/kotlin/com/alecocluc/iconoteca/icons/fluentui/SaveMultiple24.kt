package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveMultiple24: ImageVector
    get() {
        if (_SaveMultiple24 != null) {
            return _SaveMultiple24!!
        }
        _SaveMultiple24 = ImageVector.Builder(
            name = "SaveMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.25f)
                curveTo(7f, 7.49f, 8f, 8.5f, 9.25f, 8.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(3.27f)
                curveToRelative(0.37f, 0.16f, 0.72f, 0.39f, 1.01f, 0.68f)
                lineTo(17.05f, 6f)
                curveToRelative(0.6f, 0.6f, 0.95f, 1.43f, 0.95f, 2.3f)
                verticalLineToRelative(6.96f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 18f)
                horizontalLineTo(15f)
                verticalLineToRelative(-4.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-4.5f)
                curveTo(7.01f, 11f, 6f, 12f, 6f, 13.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(-0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 15.25f)
                verticalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                close()
                moveTo(7.5f, 18f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(18f)
                close()
                moveToRelative(1f, -15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(2.25f, 18f)
                curveToRelative(-1.37f, 0f, -2.6f, -0.58f, -3.46f, -1.5f)
                horizontalLineToRelative(8.96f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(8.44f)
                lineToRelative(0.55f, 0.55f)
                curveToRelative(0.6f, 0.6f, 0.95f, 1.43f, 0.95f, 2.3f)
                verticalLineToRelative(4.96f)
                arcTo(4.75f, 4.75f, 0f, false, true, 16.25f, 21f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _SaveMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _SaveMultiple24: ImageVector? = null

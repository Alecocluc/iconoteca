package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Abc: ImageVector
    get() {
        if (_Abc != null) {
            return _Abc!!
        }
        _Abc = ImageVector.Builder(
            name = "Abc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(13f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
                moveTo(8f, 10f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(15f)
                horizontalLineTo(3f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(-1.5f, 0.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(7f, 1.5f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
                moveTo(11f, 10.5f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(2f, 2.25f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _Abc!!
    }

@Suppress("ObjectPropertyName")
private var _Abc: ImageVector? = null

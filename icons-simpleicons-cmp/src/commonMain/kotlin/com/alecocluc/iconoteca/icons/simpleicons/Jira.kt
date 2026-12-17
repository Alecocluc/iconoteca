package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jira: ImageVector
    get() {
        if (_Jira != null) {
            return _Jira!!
        }
        _Jira = ImageVector.Builder(
            name = "Jira",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.571f, 11.513f)
                horizontalLineTo(0f)
                arcToRelative(5.218f, 5.218f, 0f, false, false, 5.232f, 5.215f)
                horizontalLineToRelative(2.13f)
                verticalLineToRelative(2.057f)
                arcTo(5.215f, 5.215f, 0f, false, false, 12.575f, 24f)
                verticalLineTo(12.518f)
                arcToRelative(1.005f, 1.005f, 0f, false, false, -1.005f, -1.005f)
                close()
                moveToRelative(5.723f, -5.756f)
                horizontalLineTo(5.736f)
                arcToRelative(5.215f, 5.215f, 0f, false, false, 5.215f, 5.214f)
                horizontalLineToRelative(2.129f)
                verticalLineToRelative(2.058f)
                arcToRelative(5.218f, 5.218f, 0f, false, false, 5.215f, 5.214f)
                verticalLineTo(6.758f)
                arcToRelative(1.001f, 1.001f, 0f, false, false, -1.001f, -1.001f)
                close()
                moveTo(23.013f, 0f)
                horizontalLineTo(11.455f)
                arcToRelative(5.215f, 5.215f, 0f, false, false, 5.215f, 5.215f)
                horizontalLineToRelative(2.129f)
                verticalLineToRelative(2.057f)
                arcTo(5.215f, 5.215f, 0f, false, false, 24f, 12.483f)
                verticalLineTo(1.005f)
                arcTo(1.001f, 1.001f, 0f, false, false, 23.013f, 0f)
                close()
            }
        }.build()
        return _Jira!!
    }

@Suppress("ObjectPropertyName")
private var _Jira: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HowToVote: ImageVector
    get() {
        if (_HowToVote != null) {
            return _HowToVote!!
        }
        _HowToVote = ImageVector.Builder(
            name = "HowToVote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 19f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                horizontalLineToRelative(-0.68f)
                lineToRelative(-2f, 2f)
                horizontalLineToRelative(1.91f)
                lineTo(19f, 17f)
                horizontalLineTo(5f)
                lineToRelative(1.78f, -2f)
                horizontalLineToRelative(2.05f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(6f)
                lineToRelative(-3f, 3f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.89f, 2f, 1.99f, 2f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(1f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12.048f, 12.905f)
                lineTo(8.505f, 9.362f)
                lineToRelative(4.95f, -4.95f)
                lineToRelative(3.543f, 3.543f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.11f, 7.25f)
                lineTo(14.16f, 2.3f)
                arcToRelative(0.975f, 0.975f, 0f, false, false, -1.4f, -0.01f)
                lineTo(6.39f, 8.66f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.95f, 4.95f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(6.36f, -6.36f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveToRelative(-7.06f, 5.65f)
                lineTo(8.51f, 9.36f)
                lineToRelative(4.95f, -4.95f)
                lineTo(17f, 7.95f)
                lineToRelative(-4.95f, 4.95f)
                close()
            }
        }.build()
        return _HowToVote!!
    }

@Suppress("ObjectPropertyName")
private var _HowToVote: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TabInactive: ImageVector
    get() {
        if (_TabInactive != null) {
            return _TabInactive!!
        }
        _TabInactive = ImageVector.Builder(
            name = "TabInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(286f, 880f, 268f, 862f)
                quadTo(250f, 844f, 250f, 820f)
                lineTo(250f, 710f)
                lineTo(140f, 710f)
                quadTo(116f, 710f, 98f, 692f)
                quadTo(80f, 674f, 80f, 650f)
                lineTo(80f, 604f)
                quadTo(80f, 591.25f, 88.68f, 582.62f)
                quadTo(97.35f, 574f, 110.18f, 574f)
                quadTo(123f, 574f, 131.5f, 582.62f)
                quadTo(140f, 591.25f, 140f, 604f)
                lineTo(140f, 650f)
                lineTo(250f, 650f)
                lineTo(250f, 310f)
                quadTo(250f, 286f, 268f, 268f)
                quadTo(286f, 250f, 310f, 250f)
                lineTo(650f, 250f)
                lineTo(650f, 140f)
                lineTo(605f, 140f)
                quadTo(592.25f, 140f, 583.63f, 131.32f)
                quadTo(575f, 122.65f, 575f, 109.82f)
                quadTo(575f, 97f, 583.63f, 88.5f)
                quadTo(592.25f, 80f, 605f, 80f)
                lineTo(650f, 80f)
                quadTo(674f, 80f, 692f, 98f)
                quadTo(710f, 116f, 710f, 140f)
                lineTo(710f, 250f)
                lineTo(820f, 250f)
                quadTo(844f, 250f, 862f, 268f)
                quadTo(880f, 286f, 880f, 310f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(310f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 310f)
                lineTo(310f, 310f)
                lineTo(310f, 820f)
                close()
                moveTo(109.82f, 475f)
                quadTo(97f, 475f, 88.5f, 466.37f)
                quadTo(80f, 457.75f, 80f, 445f)
                lineTo(80f, 345f)
                quadTo(80f, 332.25f, 88.68f, 323.62f)
                quadTo(97.35f, 315f, 110.18f, 315f)
                quadTo(123f, 315f, 131.5f, 323.62f)
                quadTo(140f, 332.25f, 140f, 345f)
                lineTo(140f, 445f)
                quadTo(140f, 457.75f, 131.32f, 466.37f)
                quadTo(122.65f, 475f, 109.82f, 475f)
                close()
                moveTo(109.82f, 216f)
                quadTo(97f, 216f, 88.5f, 207.37f)
                quadTo(80f, 198.75f, 80f, 186f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(185f, 80f)
                quadTo(197.75f, 80f, 206.38f, 88.68f)
                quadTo(215f, 97.35f, 215f, 110.18f)
                quadTo(215f, 123f, 206.38f, 131.5f)
                quadTo(197.75f, 140f, 185f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 186f)
                quadTo(140f, 198.75f, 131.32f, 207.37f)
                quadTo(122.65f, 216f, 109.82f, 216f)
                close()
                moveTo(344f, 140f)
                quadTo(331.25f, 140f, 322.63f, 131.32f)
                quadTo(314f, 122.65f, 314f, 109.82f)
                quadTo(314f, 97f, 322.63f, 88.5f)
                quadTo(331.25f, 80f, 344f, 80f)
                lineTo(445f, 80f)
                quadTo(457.75f, 80f, 466.38f, 88.68f)
                quadTo(475f, 97.35f, 475f, 110.18f)
                quadTo(475f, 123f, 466.38f, 131.5f)
                quadTo(457.75f, 140f, 445f, 140f)
                lineTo(344f, 140f)
                close()
                moveTo(310f, 820f)
                lineTo(310f, 310f)
                lineTo(310f, 820f)
                close()
            }
        }.build()
        return _TabInactive!!
    }

@Suppress("ObjectPropertyName")
private var _TabInactive: ImageVector? = null
